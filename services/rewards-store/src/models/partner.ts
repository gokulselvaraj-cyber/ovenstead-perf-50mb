export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';

export interface Partner {
  id: string;
  channel: string;
  approvedBy: string;
  score?: number;
  branchCode: string;
  createdAt: string;
  customerId?: string;
  accountId: string;
  active: boolean;
  updatedAt?: string;
  region: string;
  term: number;
  status?: string;
  externalId: string;
  priority: number;
  note?: string;
  ratePercent: number;
  dueDate: string;
  riskBand?: string;
  reasonCode: string;
  currency: string;
  reference?: string;
  productCode: string;
  attempts: number;
  expiryDate?: string;
  amount: number;
  effectiveDate: string;
  feeAmount?: number;
  limitAmount: number;
}
