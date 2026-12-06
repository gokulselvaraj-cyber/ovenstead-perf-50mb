export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';

export interface Token {
  id: string;
  approvedBy: string;
  channel: string;
  limitAmount?: number;
  score: number;
  priority: number;
  updatedAt?: string;
  currency: string;
  amount: number;
  active?: boolean;
  customerId: string;
  status: string;
  productCode?: string;
  region: string;
  term: number;
  attempts?: number;
  branchCode: string;
  reference: string;
  createdAt?: string;
  feeAmount: number;
  note: string;
  effectiveDate?: string;
  accountId: string;
  dueDate: string;
  riskBand?: string;
  expiryDate: string;
  externalId: string;
  ratePercent?: number;
  reasonCode: string;
}
