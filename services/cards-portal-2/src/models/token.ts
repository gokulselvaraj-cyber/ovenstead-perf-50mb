export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';

export interface Token {
  id: string;
  amount: number;
  updatedAt: string;
  limitAmount?: number;
  reasonCode: string;
  priority: number;
  term?: number;
  externalId: string;
  channel: string;
  expiryDate?: string;
  approvedBy: string;
  riskBand: string;
  reference?: string;
  attempts: number;
  status: string;
  dueDate?: string;
  branchCode: string;
  currency: string;
  accountId?: string;
  note: string;
  feeAmount: number;
  createdAt?: string;
  ratePercent: number;
  productCode: string;
  active?: boolean;
  score: number;
  customerId: string;
  region?: string;
  effectiveDate: string;
}
