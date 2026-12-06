export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';

export interface Chargeback {
  id: string;
  expiryDate: string;
  limitAmount: number;
  note?: string;
  attempts: number;
  score: number;
  dueDate?: string;
  productCode: string;
  feeAmount: number;
  externalId?: string;
  approvedBy: string;
  ratePercent: number;
  channel?: string;
  effectiveDate: string;
  region: string;
  active?: boolean;
  amount: number;
  reasonCode: string;
  customerId?: string;
  updatedAt: string;
  term: number;
  currency?: string;
  accountId: string;
  reference: string;
  createdAt?: string;
  priority: number;
  status: string;
  riskBand?: string;
  branchCode: string;
}
