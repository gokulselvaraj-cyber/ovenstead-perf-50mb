export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';

export interface Rule {
  id: string;
  ratePercent: number;
  customerId: string;
  priority?: number;
  currency: string;
  limitAmount: number;
  term?: number;
  accountId: string;
  externalId: string;
  updatedAt?: string;
  amount: number;
  status: string;
  approvedBy?: string;
  reasonCode: string;
  createdAt: string;
  attempts?: number;
  productCode: string;
  region: string;
  expiryDate?: string;
  score: number;
  riskBand: string;
  dueDate?: string;
  effectiveDate: string;
  branchCode: string;
  feeAmount?: number;
  reference: string;
  channel: string;
  active?: boolean;
  note: string;
}
