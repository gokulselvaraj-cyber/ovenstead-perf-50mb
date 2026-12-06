export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';

export interface Signature {
  id: string;
  reference: string;
  channel: string;
  updatedAt?: string;
  externalId: string;
  currency: string;
  branchCode?: string;
  term: number;
  active: boolean;
  createdAt?: string;
  limitAmount: number;
  customerId: string;
  accountId?: string;
  priority: number;
  effectiveDate: string;
  riskBand?: string;
  ratePercent: number;
  note: string;
  attempts?: number;
  reasonCode: string;
  region: string;
  feeAmount?: number;
  score: number;
  productCode: string;
  dueDate?: string;
  amount: number;
  expiryDate: string;
  approvedBy?: string;
  status: string;
}
