export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';

export interface Partner {
  id: string;
  ratePercent: number;
  reference: string;
  limitAmount?: number;
  region: string;
  reasonCode: string;
  expiryDate?: string;
  accountId: string;
  priority: number;
  note?: string;
  customerId: string;
  channel: string;
  effectiveDate?: string;
  externalId: string;
  amount: number;
  active?: boolean;
  score: number;
  branchCode: string;
  createdAt?: string;
  feeAmount: number;
  attempts: number;
  productCode?: string;
  currency: string;
  term: number;
  approvedBy?: string;
  status: string;
  dueDate: string;
  riskBand?: string;
  updatedAt: string;
}
